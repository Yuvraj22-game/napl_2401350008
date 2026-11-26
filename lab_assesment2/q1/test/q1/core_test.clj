(ns q1.core-test
  (:require [clojure.test :refer :all]
            [q1.core :as core]))

(deftest invalid-request-returns-bad-request
  (let [result (core/app "target/does-not-exist.db"
                         {:request-method :post
                          :uri "/api/sales"
                          :body (java.io.StringReader. "{\"quantity\": 0}")})]
    (is (= 400 (:status result)))))

(deftest unknown-route-returns-not-found
  (is (= 404 (:status (core/app "unused.db" {:request-method :get :uri "/unknown"})))))
