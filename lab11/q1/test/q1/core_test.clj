(ns q1.core-test
  (:require [clojure.test :refer :all]
            [q1.core :refer :all]))

 (import '[java.util ArrayList HashMap])

(deftest static-method-test
  (is (= 25 (absolute-value -25)))
  (is (instance? Long (current-time-millis)))
  (is (pos? (current-time-millis))))

(deftest array-list-test
  (let [values (create-array-list [10 20 30])]
    (is (instance? ArrayList values))
    (is (= 3 (.size values)))
    (is (= 20 (.get values 1)))
    (.add values 40)
    (is (= [10 20 30 40] (vec values)))))

(deftest hash-map-test
  (let [values (create-hash-map {"name" "Yuvraj"
                                 "course" "Clojure"})]
    (is (instance? HashMap values))
    (.put values "language" "Clojure")
    (is (= "Yuvraj" (.get values "name")))
    (is (= "Clojure" (.get values "language")))
    (is (= 3 (.size values)))
    (is (= "Yuvraj" (get (into {} values) "name")))))

(deftest collection-conversion-test
  (let [clojure-vector [1 2 3]
        java-list (create-array-list clojure-vector)]
    (is (= [1 2 3] (vec java-list)))
    (is (instance? ArrayList java-list))
    (is (= [1 2 3] clojure-vector))))
