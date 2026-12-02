(ns aoc.y2026.day01-test
  (:require [aoc.input.y2026.day01 :as input]
            [aoc.sample.y2026.day01 :as sample]
            [aoc.y2026.day01 :as sut]
            [clojure.test :refer [deftest is]]))

; https://adventofcode.com/2026/day/1

(deftest test-part-1
  (is (zero? (sut/part-1 "")))
  (is (= 1 (sut/part-1 "1")))
  (is (= 2 (sut/part-1 "1 2")))
  (is (= 30 (sut/part-1 "2 3 5")))
  (is (= 42 (sut/part-1 "2 2 3 3 5 7 7")))
  (is (= 186276 (sut/part-1 sample/data)))
  (is (= 43117448 (sut/part-1 input/data))))

(deftest test-part-2
  (is (zero? (sut/part-2 "")))
  (is (= 1 (sut/part-2 "1")))
  (is (= 2 (sut/part-2 "1 2")))
  (is (= 30 (sut/part-2 "2 3 5")))
  (is (= 110 (sut/part-2 "2 3 3 5 7 7 11")))
  (is (= 193050 (sut/part-2 sample/data)))
  (is (= 9623400 (sut/part-2 input/data))))
