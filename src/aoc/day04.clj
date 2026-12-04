(ns aoc.day04
  (:require [aoc.fetch :as f]
            [clojure.string :as str]))

(def input (f/input 4))

(defn get-barcodes [s] (->> (str/split s #"\n")))

(defn match? [parts]
  (->> (for [idx (range (count (first parts)))]
         (map #(get % idx \?) parts))
       (every? #(->> %
                     (filter (complement #{\?}))
                     dedupe
                     count
                     (> 2)))))

(defn calculate-cost
  ([barcode]
   (calculate-cost barcode 1))
  
  ([barcode cost]
   (if (match? (partitionv cost cost (repeat cost \?) barcode))
     cost
     (recur barcode (inc cost)))))

(defn part1 [s]
  (->> s
       get-barcodes
       (map calculate-cost)
       (reduce +)))

(defn part2 [s]
  (-> s
       (str/replace #"\n" "")
       part1))

(comment
  (part1 input)
  (part2 input))
