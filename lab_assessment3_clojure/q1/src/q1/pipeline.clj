(ns q1.pipeline)

(def sample-sales
  [{:product "Laptop" :category "Electronics" :quantity 2 :unit-price 75000.0}
   {:product "Notebook" :category "Stationery" :quantity 10 :unit-price 120.0}
   {:product "Headphones" :category "Electronics" :quantity 3 :unit-price 2500.0}
   {:product "Chair" :category "Furniture" :quantity 4 :unit-price 4500.0}
   {:product "Coffee Mug" :category "Kitchen" :quantity 6 :unit-price 350.0}])

(defn valid-sale?
  "Returns true for a sale with required text and positive numeric values."
  [sale]
  (and (string? (:product sale))
       (not-empty (:product sale))
       (string? (:category sale))
       (not-empty (:category sale))
       (number? (:quantity sale))
       (pos? (:quantity sale))
       (number? (:unit-price sale))
       (pos? (:unit-price sale))))

(defn add-total
  [sale]
  (assoc sale :total (* (:quantity sale) (:unit-price sale))))

(defn process-sales
  "Filters invalid sales, maps totals onto valid sales, and reduces statistics."
  [sales]
  (let [valid-sales (->> sales
                         (filter valid-sale?))
        sales-with-totals (->> valid-sales
                               (map add-total))
        totals (reduce (fn [summary sale]
                         (-> summary
                             (update :total-units + (:quantity sale))
                             (update :total-revenue + (:total sale))))
                       {:total-units 0 :total-revenue 0.0}
                       sales-with-totals)
        count (count sales-with-totals)]
    (assoc totals
           :valid-sales count
           :average-sale-value (if (pos? count)
                                 (/ (:total-revenue totals) count)
                                 0.0)
           :sales (vec sales-with-totals))))
