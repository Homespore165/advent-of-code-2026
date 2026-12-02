(ns homespore165.days.day1
  (:require [clojure.string :as str])
  (:gen-class))

(slurp "resources/day1.txt")

(defn day-1-part-1 []
  (->> (slurp "resources/day1.txt")
       (str/split-lines)
       (frequencies)
       (sort-by second)
       (reverse)
       (take 3)
       (map first)
       (map Integer/parseInt)
       (apply *)
       (println)))

(defn day-1-part-2 []
  (->> (slurp "resources/day1.txt")
       (str/split-lines)
       (frequencies)
       (sort-by second)
       (take 3)
       (map first)
       (map Integer/parseInt)
       (apply *)
       (println)))

(defn run []
  (println "---Day 1 part 1---")
  (day-1-part-1)
  (println "---Day 1 part 2---")
  (day-1-part-2))
