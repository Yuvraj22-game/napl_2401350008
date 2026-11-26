(ns q1.database
  (:require [q1.pipeline :as pipeline])
  (:import [java.sql DriverManager]))

(def database-path "sales.db")

(defn open-connection
  [path]
  (Class/forName "org.sqlite.JDBC")
  (DriverManager/getConnection (str "jdbc:sqlite:" path)))

(defn create-table!
  [path]
  (try
    (with-open [connection (open-connection path)
                statement (.createStatement connection)]
      (.executeUpdate statement
                      "CREATE TABLE IF NOT EXISTS sales
                       (id INTEGER PRIMARY KEY AUTOINCREMENT,
                        product TEXT NOT NULL,
                        category TEXT NOT NULL,
                        quantity INTEGER NOT NULL CHECK (quantity > 0),
                        unit_price REAL NOT NULL CHECK (unit_price > 0))"))
    true
    (catch java.sql.SQLException error
      (println "Database table error:" (.getMessage error))
      (throw error))))

(defn all-sales
  [path]
  (try
    (with-open [connection (open-connection path)
                statement (.createStatement connection)
                result-set (.executeQuery statement
                                          "SELECT id, product, category, quantity, unit_price
                                           FROM sales ORDER BY id")]
      (loop [sales []]
        (if (.next result-set)
          (recur (conj sales
                       {:id (.getInt result-set "id")
                        :product (.getString result-set "product")
                        :category (.getString result-set "category")
                        :quantity (.getInt result-set "quantity")
                        :unit-price (.getDouble result-set "unit_price")}))
          sales)))
    (catch java.sql.SQLException error
      (println "Database read error:" (.getMessage error))
      (throw error))))

(defn insert-sale!
  [path sale]
  (try
    (with-open [connection (open-connection path)
                statement (.prepareStatement
                           connection
                           "INSERT INTO sales (product, category, quantity, unit_price)
                            VALUES (?, ?, ?, ?)")]
      (.setString statement 1 (:product sale))
      (.setString statement 2 (:category sale))
      (.setInt statement 3 (:quantity sale))
      (.setDouble statement 4 (:unit-price sale))
      (.executeUpdate statement)
      (last (all-sales path)))
    (catch java.sql.SQLException error
      (println "Database insert error:" (.getMessage error))
      (throw error))))

(defn initialize-db!
  [path]
  (create-table! path)
  (when (empty? (all-sales path))
    (doseq [sale pipeline/sample-sales]
      (insert-sale! path sale)))
  true)
