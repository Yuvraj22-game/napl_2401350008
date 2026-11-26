(ns q1.core
  (:require [clojure.data.json :as json]
            [q1.database :as database]
            [q1.pipeline :as pipeline]
            [ring.adapter.jetty :refer [run-jetty]]
            [ring.util.response :as response])
  (:gen-class))

(defn json-response
  [status body]
  (-> (response/response (json/write-str body))
      (response/status status)
      (response/content-type "application/json")))

(defn request-sale
  [request]
  (try
    (json/read-str (slurp (:body request)) :key-fn keyword)
    (catch Exception _
      nil)))

(defn app
  ([request] (app database/database-path request))
  ([path request]
   (try
     (cond
       (and (= :get (:request-method request)) (= "/" (:uri request)))
       (json-response 200 {:name "Sales Data Pipeline API" :status "ok"})

       (and (= :get (:request-method request)) (= "/api/sales" (:uri request)))
       (json-response 200 {:sales (database/all-sales path)})

       (and (= :get (:request-method request)) (= "/api/summary" (:uri request)))
       (json-response 200 (pipeline/process-sales (database/all-sales path)))

       (and (= :post (:request-method request)) (= "/api/sales" (:uri request)))
       (let [sale (request-sale request)]
         (if (pipeline/valid-sale? sale)
           (json-response 201 {:sale (database/insert-sale! path sale)})
           (json-response 400 {:error "Sale must contain non-empty product and category, and positive quantity and unit-price"})))

       (#{"/" "/api/sales" "/api/summary"} (:uri request))
       (json-response 405 {:error "Method not allowed"})

       :else
       (json-response 404 {:error "Not found"}))
     (catch java.sql.SQLException _
       (json-response 500 {:error "Database operation failed"}))
     (catch Exception _
       (json-response 500 {:error "Unexpected server error"})))))

(defn -main
  [& _]
  (database/initialize-db! database/database-path)
  (println "Sales API running on http://localhost:3000")
  (run-jetty app {:port 3000 :join? true}))
