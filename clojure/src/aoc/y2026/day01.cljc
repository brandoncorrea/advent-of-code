(ns aoc.y2026.day01
  (:require [aoc.util :as util]))

(defn- top-three-ids [f digits]
  (->> (frequencies digits)
       (sort-by f)
       (take 3)
       (map first)))

(defn- top-id-product [f s]
  (if-let [digits (seq (util/digits s))]
    (util/product (top-three-ids f digits))
    0))

(defn part-1 [s]
  (top-id-product (comp - second) s))

(defn part-2 [s]
  (top-id-product second s))
