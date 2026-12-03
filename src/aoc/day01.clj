(ns aoc.day01
  (:require [aoc.fetch :as f]
            [clojure.string :as str]))

(def input (f/input 1))

(defn solution [s top-three?]
  (->> s
       (#(str/split % #"\n"))
       (group-by identity)
       (sort-by (comp count second))
       (#(if top-three?
           (reverse %)
           %))
       (take 3)
       (map (comp Integer/parseInt first))
       (reduce *)))

(defn part1 [s]
  (solution s true))

(defn part2 [s]
  (solution s false))

(comment
  (part1 input)
  (part2 input))
