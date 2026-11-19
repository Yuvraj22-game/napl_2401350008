(ns q2.core-test
  (:require [clojure.test :refer :all]
            [q2.core :refer :all]))

(deftest divide-test
  (is (= 5 (/ 10 2)))
  (is (thrown? ArithmeticException (divide 10 0))))

(deftest null-pointer-test
  (is (thrown? NullPointerException (dereference-nil nil)))
  (is (thrown? NullPointerException (.length nil))))

(deftest ex-info-test
  (is (= {:status :ok :age 25} (throw-invalid-age 25)))
  (try
    (throw-invalid-age -5)
    (catch clojure.lang.ExceptionInfo e
      (is (= "Invalid age" (ex-message e)))
      (is (= {:error :invalid-age
              :age -5
              :allowed-range "0 or greater"}
             (ex-data e))))))

(deftest graceful-recovery-test
  (let [recovered (handle-custom -5)]
    (is (= :recovered (:status recovered)))
    (is (= "Invalid age" (:message recovered)))
    (is (= :invalid-age (get-in recovered [:data :error])))
    (is (= -5 (get-in recovered [:data :age])))))
