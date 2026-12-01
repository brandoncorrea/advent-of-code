(ns aoc.util
  (:require [clojure.string :as str]))

(defn parse-longs [coll] (map parse-long coll))
(defn digits [s] (map parse-long (re-seq #"\d+" s)))
(defn sum [vals] (apply + vals))
(defn sum-by [f coll] (reduce #(+ %1 (f %2)) 0 coll))
(defn max-by [f coll] (apply max (map f coll)))
(defn min-by [f coll] (apply min (map f coll)))
(defn product [vals] (apply * vals))
(defn rsort [coll] (sort-by - coll))

(defn count-where [pred coll]
  (reduce #(cond-> %1 (pred %2) inc) 0 coll))

(defn lt? [vals] (apply < vals))
(defn ->words [s] (str/split s #"\s"))

(defn char-code [c]
  #?(:cljs    (js-invoke c "charCodeAt" 0)
     :default (int c)))

(defn populated-lines [s]
  (->> (some-> s str/split-lines)
       (remove str/blank?)))

(defn ffilter [pred coll]
  (reduce #(when (pred %2) (reduced %2)) nil coll))

(defn render-template [template mapping]
  (reduce
    (fn [src [key value]] (str/replace src (str "!" key "!") (str value)))
    template
    (seq mapping)))