(ns aoc.y2026.day03
  (:require [clojure.string :as str]
            [aoc.util :as util]))

(defn ->forest [s]
  (mapv (comp vec seq) (str/split-lines s)))

(defn tree? [forest node] (= \# (get-in forest node)))

(defn- neighbors [[row col] length] 
  #{[(+ row length) col]
    [row (+ col length)]
    [(+ row length) (+ col length)]})

(defn- ->nodes [forest]
  (let [size (count forest)]
    (for [row (range (dec size))
          col (range (dec size))]
      [row col])))

(defn- distance-to-edge [forest [row col]]
  (- (count forest) (max row col)))

(defn- square-tree-nodes? [forest node length]
  (every? #(tree? forest %) (neighbors node length)))

(defn- count-square-neighbors [forest node] 
  (->> (range 1 (distance-to-edge forest node))
       (util/count-where #(square-tree-nodes? forest node %))))

(defn- squares-in [forest]
  (->> (->nodes forest)
       (filter #(tree? forest %))
       (map #(count-square-neighbors forest %))
       (reduce +)))

(defn part-1 [n]
  (squares-in (->forest n)))

#_(defn part-2 [n]
  )
