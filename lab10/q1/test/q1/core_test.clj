(ns q1.core-test
  (:require [clojure.test :refer :all]
            [q1.core :refer :all]))

(deftest immutable-list-test
  (let [original '(1 2 3)
        result (conj original 0)]
    (is (= '(1 2 3) original))
    (is (= '(0 1 2 3) result))))

(deftest immutable-vector-test
  (let [original [10 20 30]
        result (conj original 40)]
    (is (= [10 20 30] original))
    (is (= [10 20 30 40] result))
    (is (= 20 (get original 1)))
    (is (= 3 (count original)))))

(deftest immutable-map-test
  (let [original {:name "Yuvraj" :course "Clojure"}
        result (assoc original :language "Clojure")]
    (is (= {:name "Yuvraj" :course "Clojure"} original))
    (is (= "Clojure" (get result :language)))
    (is (= 1 (count (dissoc original :course))))))

(deftest immutable-set-test
  (let [original #{:red :green :blue}
        result (conj original :yellow)]
    (is (= #{:red :green :blue} original))
    (is (= #{:red :green :blue :yellow} result))
    (is (contains? original :red))
    (is (not (contains? (disj original :green) :green)))))
