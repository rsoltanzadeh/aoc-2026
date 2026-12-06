(ns aoc.day05
  (:require [aoc.fetch :as f]
            [clojure.string :as str]))

(def input (f/input 5))

(def buttons (vec (cons "*1" ;; identity button added so we only have to consider exactly 3 button presses
                        (map
                         #(subs % 1 (dec (count %)))
                         (-> input
                             (str/trim)
                             (str/split #" "))))))

(def operators
  {#"^(\d)$"       (fn [acc [curr]] (if (= acc "0")
                                      curr
                                      (str acc curr)))
   #"^\*(\d)$"     (fn [acc [curr]] (str (* (Integer/parseInt acc) (Integer/parseInt curr))))
   #"^/(\d)$"      (fn [acc [curr]] (str (quot (Integer/parseInt acc) (Integer/parseInt curr))))
   #"^(\d)->(\d)$" (fn [acc [before after]]
                     (str/replace acc before after))
   #"^oct$"        (fn [acc _] (str (Integer/toString (Integer/parseInt acc) 8)))
   #"^bksp$"       (fn [acc _] (let [result (subs acc 0 (dec (count acc)))]
                                 (if (empty? result)
                                   "0"
                                   result)))})

(defn press-button [acc button]
  (let [[arg f] (some (fn [[regex f]]
                        (when-let [match (next (re-find regex button))]
                          [match f]))
                      operators)]
    (f acc arg)))

(defn part1 [s]
  (->> (for [idx1 (range (count buttons))
             idx2 (range (count buttons))
             idx3 (range (count buttons))]
         (reduce press-button
                 "0"
                 [(get buttons idx1)
                  (get buttons idx2)
                  (get buttons idx3)]))
       set
       (map Integer/parseInt)
       (reduce + 0)))

(def press-button2
  (memoize (fn [acc button]
             (let [result (press-button acc button)]
               (if (> (count result) 4)
                 acc
                 result)))))

(def cache (atom #{"0"}))
(def flag (atom true))

(defn part2 [s]
  (while @flag
    (let [newCache (set (for [v @cache
                              b buttons]
                          (press-button2 v b)))]
      (if (= newCache @cache)
        (do
          (reset! flag false)
          (print (->> @cache
                      (map Integer/parseInt)
                      (reduce + 0))))
        (do
          (print [(count @cache) (count newCache)])
          (swap! cache clojure.set/union newCache))))))

(comment
  (part1 input)
  (part2 input))
