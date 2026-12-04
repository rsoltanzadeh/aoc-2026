(ns aoc.day03
  (:require [aoc.fetch :as f]
            [clojure.string :as str]))

(def input (f/input 3)) ;; 141 x 141

(def layout (->> (str/split input #"\n")
                 (map (fn [row] (->> (str/split row #"")
                                     (map #(= "#" %)))))))

(defn tree? [x y]
  (and (< x 141)
       (< y 141)
       (-> layout
           (nth x)
           (nth y))))

(defn square?
  "Is there a square of a certain size with its \"smallest\" corner at (x,y)?"
  [size x y]
  (let [x2 (dec (+ x size))
        y2 (dec (+ y size))]
    (and (tree? x y)
         (tree? x2 y)
         (tree? x y2)
         (tree? x2 y2))))

(defn part1 [s]
  (->>
   (for [x    (range 141)
         y    (range 141)
         size (range 2 142)]
     (square? size x y))
   (filter identity)
   count))

(defn part2 [s])

(comment
  (part1 input)
  (part2 input))
