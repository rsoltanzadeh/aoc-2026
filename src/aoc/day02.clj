(ns aoc.day02
  (:require [aoc.fetch :as f]
            [clojure.string :as str]))

(def input (str/trim (f/input 2)))

(defn distance [[from to]]
  (let [get-idx (partial str/index-of "roygbv")
        d       (mod (+ 6 (- (get-idx to)
                             (get-idx from)))
                     6)]
    (if (= 0 d)
      6
      d)))

(defn walk [s]
  (->> (str/split (str "r" s) #"")
       (partition 2 1)
       (map distance)
       (reduce +)))

(defn part1 [s]
  (walk s))

(defn part2 [s]
  (->> (frequencies s)
       (sort-by #(- (distance [\r (first %)])))
       (mapcat (fn [[ch n]] (repeat n ch)))
       (apply str)
       walk))

(comment
  (part1 input)
  (part2 input))
