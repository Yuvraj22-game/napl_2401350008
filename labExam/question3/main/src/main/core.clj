(ns main.core
  (:gen-class))

(defn parse-number [s]
  (try
    (Integer/parseInt s)
    (catch NumberFormatException _
      "Not a number")
    (finally
      (println "Parsing done"))))

(defn get-item [v i]
  (try
    (nth v i)
    (catch IndexOutOfBoundsException _
      "Index out of range")))

(defn check-marks [m]
  (if (<= 0 m 100)
    "Valid marks"
    (throw (ex-info "Invalid marks" {:marks m}))))

(defn -main [& _]
  (prn (parse-number "42"))
  (prn (parse-number "abc"))
  (prn (get-item [10 20 30] 1))
  (prn (get-item [10 20 30] 5))
  (prn (check-marks 85))
  (try
    (prn (check-marks 120))
    (catch clojure.lang.ExceptionInfo e
      (prn (ex-message e))
      (prn (ex-data e)))))