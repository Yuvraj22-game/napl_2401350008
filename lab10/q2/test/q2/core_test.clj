(ns q2.core-test
  (:require [clojure.test :refer :all]
            [q2.core :refer :all]))

(deftest vector-sequence-test
  (let [values [1 2 3 4 5 6]]
    (is (= '(1 4 9 16 25 36) (square-all values)))
    (is (= '(2 4 6) (even-elements values)))
    (is (= 21 (sequence-sum values)))
    (is (= 6 (sequence-max values)))
    (is (= '(1 2 3) (take 3 values)))
    (is (= '(3 4 5 6) (drop 2 values)))
    (is (= '(4 16 36) (chained-example values)))))

(deftest list-sequence-test
  (let [values '(8 3 10 7 12)]
    (is (= '(64 9 100 49 144) (square-all values)))
    (is (= '(8 10 12) (even-elements values)))
    (is (= 40 (sequence-sum values)))
    (is (= 12 (sequence-max values)))
    (is (= '(8 3 10) (take 3 values)))
    (is (= '(10 7 12) (drop 2 values)))
    (is (= '(64 100 144) (chained-example values)))))
