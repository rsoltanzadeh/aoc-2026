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

(defn solution2 [s least-common?]
  (->> s
       (#(str/split % #"\n"))
       frequencies
       (sort-by second)
       (#(if least-common?
           %
           (reverse %)))
       (take 3)
       (map (comp Integer/parseInt first))
       (reduce *)))

(defn part1 [s]
  (solution2 s false))

(defn part2 [s]
  (solution2 s true))

(comment
  (part1 input)
  (part2 input))
