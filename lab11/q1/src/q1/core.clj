(ns q1.core
  (:import [java.util ArrayList HashMap])
  (:gen-class))

(defn absolute-value
  [number]
  (Math/abs number))

(defn current-time-millis
  []
  (System/currentTimeMillis))

(defn create-array-list
  [values]
  (ArrayList. values))

(defn create-hash-map
  [entries]
  (let [hash-map (HashMap.)]
    (doseq [[key value] entries]
      (.put hash-map key value))
    hash-map))

(defn -main
  "Demonstrate interoperability with Java classes and collections."
  [& args]
  (let [absolute (absolute-value -25)
        time-millis (current-time-millis)
        array-list (create-array-list [10 20 30])
        hash-map (create-hash-map {"name" "Yuvraj" "course" "Clojure"})
        clojure-vector [1 2 3]
        java-list (create-array-list clojure-vector)]
    (println "Static method Math/abs(-25):" absolute)
    (println "Static method System/currentTimeMillis:" time-millis)

    (println "\nArrayList object:")
    (println "  size:" (.size array-list))
    (println "  value at index 1:" (.get array-list 1))
    (.add array-list 40)
    (println "  after add:" (vec array-list)
             "(Java list to Clojure vector)")

    (println "\nHashMap object:")
    (.put hash-map "language" "Clojure")
    (println "  value for name:" (.get hash-map "name"))
    (println "  size:" (.size hash-map))
    (println "  Java map to Clojure map:" (into {} hash-map))

    (println "\nClojure/Java collection conversion:")
    (println "  Clojure vector -> Java ArrayList:" java-list)
    (println "  Java ArrayList -> Clojure vector:" (vec java-list))
    (println "  Clojure vector remains unchanged:" clojure-vector)))
