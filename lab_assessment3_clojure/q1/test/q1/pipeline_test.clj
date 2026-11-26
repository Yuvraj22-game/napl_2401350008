(ns q1.pipeline-test
  (:require [clojure.test :refer :all]
            [q1.pipeline :as pipeline]))

(def test-sales
  [{:product "Pen" :category "Stationery" :quantity 2 :unit-price 10.0}
   {:product "Invalid" :category "Test" :quantity 0 :unit-price 10.0}
   {:product "Bag" :category "Fashion" :quantity 3 :unit-price 100.0}])

(deftest pipeline-processes-sales
  (let [summary (pipeline/process-sales test-sales)]
    (is (= 2 (:valid-sales summary)))
    (is (= 5 (:total-units summary)))
    (is (= 320.0 (:total-revenue summary)))
    (is (= 160.0 (:average-sale-value summary)))
    (is (= 20.0 (:total (first (:sales summary)))))))
