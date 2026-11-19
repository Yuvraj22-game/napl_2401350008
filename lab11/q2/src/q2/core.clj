(ns q2.core
  (:gen-class))

(defn divide
  [numerator denominator]
  (/ numerator denominator))

(defn dereference-nil
  [value]
  (.length value))

(defn throw-invalid-age
  [age]
  (if (or (not (integer? age)) (neg? age))
    (throw (ex-info "Invalid age"
                    {:error :invalid-age
                     :age age
                     :allowed-range "0 or greater"}))
    {:status :ok
     :age age}))

(defn handle-arithmetic
  []
  (try
    (println "  Result:" (divide 10 0))
    (catch ArithmeticException e
      (println "  Caught ArithmeticException:" (ex-message e)))
    (finally
      (println "  finally: arithmetic operation completed"))))

(defn handle-null-pointer
  []
  (try
    (println "  Result:" (dereference-nil nil))
    (catch NullPointerException e
      (println "  Caught NullPointerException:" (ex-message e)))
    (finally
      (println "  finally: null check completed"))))

(defn handle-custom
  [age]
  (try
    (throw-invalid-age age)
    (catch clojure.lang.ExceptionInfo e
      (println "  Caught custom ex-info:")
      (println "    message:" (ex-message e))
      (println "    data:" (ex-data e))
      {:status :recovered
       :message (ex-message e)
       :data (ex-data e)})
    (finally
      (println "  finally: custom validation completed"))))

(defn -main
  "Demonstrate Clojure exception handling."
  [& args]
  (println "1. ArithmeticException:")
  (handle-arithmetic)

  (println "\n2. NullPointerException:")
  (handle-null-pointer)

  (println "\n3. Custom ex-info exception:")
  (println "  Valid age:" (throw-invalid-age 25))
  (println "  Invalid age recovered:")
  (handle-custom -5))
