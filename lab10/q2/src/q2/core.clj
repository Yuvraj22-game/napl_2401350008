(ns q2.core
  (:gen-class))

(defn square-all
  [numbers]
  (map #(* % %) numbers))

(defn even-elements
  [numbers]
  (filter even? numbers))

(defn sequence-sum
  [numbers]
  (reduce + 0 numbers))

(defn sequence-max
  [numbers]
  (reduce max numbers))

(defn chained-example
  [numbers]
  (->> numbers
       (filter even?)
       (map #(* % %))
       (take 3)))

(defn slice-example
  [numbers]
  {:dropped (drop 2 numbers)
   :taken (take 3 numbers)})

(defn -main
  "Demonstrate sequence processing operations."
  [& args]
  (let [vector-values [1 2 3 4 5 6]
        list-values '(8 3 10 7 12)]
    (println "Collection 1 (vector):" vector-values)
    (println "map (squares):" (vec (square-all vector-values)))
    (println "filter (evens):" (vec (even-elements vector-values)))
    (println "reduce (sum):" (sequence-sum vector-values))
    (println "take 4:" (vec (take 4 vector-values)))
    (println "drop 2:" (vec (drop 2 vector-values)))
    (println "threading map/filter/take:" (vec (chained-example vector-values)))

    (println "\nCollection 2 (list):" list-values)
    (println "map (squares):" (vec (square-all list-values)))
    (println "filter (evens):" (vec (even-elements list-values)))
    (println "reduce (sum):" (sequence-sum list-values))
    (println "reduce (maximum):" (sequence-max list-values))
    (println "take and drop:")
    (println "  take 3:" (vec (take 3 list-values)))
    (println "  drop 2:" (vec (drop 2 list-values)))
    (println "threading filter/map/take:" (vec (chained-example list-values)))))
