(ns homespore165.advent-of-code-2026
  (:import [java.io File])
  (:gen-class))

(defn run-day [day]
  (let [run (requiring-resolve
             (symbol (str "homespore165.days.day" day) "run"))]
    (run)))

(defn run-all []
  (->> (File. "src/homespore165/days")
      (.list)
      (count)
      (inc)
      (range 1)
      (mapv #(run-day %))))

(defn -main
  [& args]
  (if-let [day (:day (first args))]
    (run-day day)
    (run-all)))
