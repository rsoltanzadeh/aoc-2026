(ns aoc.fetch
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.string :as str])
  (:import (java.net URI)
           (java.net.http HttpClient HttpRequest HttpResponse$BodyHandlers)))

(def config (edn/read-string (slurp "config.edn")))

(defn- download [day]
  (let [{:keys [year session user-agent]} config
        req  (-> (HttpRequest/newBuilder
                  (URI. (format "https://adventofcode.com/%d/day/%d/input" year day)))
                 (.header "Cookie" (str "session=" session))
                 (.header "User-Agent" user-agent)
                 (.build))
        resp (.send (HttpClient/newHttpClient) req (HttpResponse$BodyHandlers/ofString))]
    (if (= 200 (.statusCode resp))
      (.body resp)
      (throw (ex-info "Fetch failed" {:status (.statusCode resp) :body (.body resp)})))))

(defn input
  "Returns the input for `day`, downloading it the first time."
  [day]
  (let [f (io/file (format "inputs/day%02d.txt" day))]
    (when-not (.exists f)
      (io/make-parents f)
      (spit f (download day)))
    (slurp f)))

(defn new-day
  "Copies template/day00.clj to src/aoc/dayNN.clj, filling in the day number."
  [day]
  (let [f (io/file (format "src/aoc/day%02d.clj" day))]
    (when-not (.exists f)
      (spit f (-> (slurp "template/day00.clj")
                  (str/replace "aoc.day00" (format "aoc.day%02d" day))
                  (str/replace "(f/input 0)" (format "(f/input %d)" day)))))
    (str f)))

(comment
  (new-day 4))
