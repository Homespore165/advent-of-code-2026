(ns homespore165.days.day2
  (:require [clojure.string :as str])
  (:gen-class))

(def rules {:r {:r 6 :o 1 :y 2 :g 3 :b 4 :v 5}
            :o {:r 5 :o 6 :y 1 :g 2 :b 3 :v 4}
            :y {:r 4 :o 5 :y 6 :g 1 :b 2 :v 3}
            :g {:r 3 :o 4 :y 5 :g 6 :b 1 :v 2}
            :b {:r 2 :o 3 :y 4 :g 5 :b 6 :v 1}
            :v {:r 1 :o 2 :y 3 :g 4 :b 5 :v 6}})

(defn day-2-part-1 [pos acc program]
  (if (empty? program)
    acc
    (let [next-pos (keyword (str (first program)))
          next-acc (+ acc (get-in rules [pos next-pos]))
          next-program (rest program)]
      (recur next-pos next-acc next-program))))

(defn day-2-part-2 [pos acc program]
  (loop [pos pos
         acc acc
         freq (frequencies (map #(keyword (str %)) program))]
    (if (empty? freq)
      (day-2-part-1 :r 0 acc)
      (let [next-pos (->> (get rules pos)
                          (filter (fn [[color _]] (contains? freq color)))
                          (sort-by val >)
                          ffirst)
            next-acc (str acc (apply str (repeat (get freq next-pos)
                                                 (name next-pos))))]
        (recur next-pos next-acc (dissoc freq next-pos))))))

(defn run []
  (let [input (str/trim (slurp "resources/day2.txt"))]
    (println "---Day 2 part 1---")
    (println (day-2-part-1 :r 0 input))
    (println "---Day 2 part 2---")
    (println (day-2-part-2 :r "" input))))
