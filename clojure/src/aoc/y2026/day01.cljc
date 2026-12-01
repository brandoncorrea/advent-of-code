(ns aoc.y2026.day01
  (:require [aoc.util :as util]))

(defn- top-three-ids [comp digits]
  (->> (frequencies digits)
       (sort-by comp)
       (take 3)
       (map first)))

(defn- top-id-product [comp s]
  (if-let [digits (seq (util/digits s))]
    (util/product (top-three-ids comp digits))
    0))

(defn part-1 [s]
  (top-id-product (comp - second) s))

(defn part-2 [s]
  (top-id-product second s))
