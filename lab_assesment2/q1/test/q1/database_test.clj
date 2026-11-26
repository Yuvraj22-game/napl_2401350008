(ns q1.database-test
  (:require [clojure.java.io :as io]
            [clojure.test :refer :all]
            [q1.database :as database]))

(deftest database-inserts-and-reads
  (let [path (str "target/test-sales-" (System/currentTimeMillis) ".db")
        sale {:product "Test Product" :category "Test" :quantity 2 :unit-price 15.5}]
    (try
      (database/create-table! path)
      (database/insert-sale! path sale)
      (is (= sale (select-keys (first (database/all-sales path))
                               [:product :category :quantity :unit-price])))
      (finally
        (.delete (io/file path))))))
