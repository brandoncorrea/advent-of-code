(ns aoc.y2026.day02)

(def colors "roygbv")
(defn ->path [] (map-indexed vector (cycle colors)))

(def reverse-color-index
  (->> (take (count colors) (rest (->path)))
       (reduce (fn [m [idx color]] (assoc m color (- idx))) {})))

(defn walk-to [path destination]
  (drop-while #(not= destination (second %)) (rest path)))

(defn part-1 [waypoints]
  (ffirst (reduce walk-to (->path) waypoints)))

(defn part-2 [waypoints]
  (part-1 (sort-by reverse-color-index waypoints)))
