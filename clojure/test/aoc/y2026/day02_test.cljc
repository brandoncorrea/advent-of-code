(ns aoc.y2026.day02-test
  (:require [aoc.input.y2026.day02 :as input]
            [aoc.y2026.day02 :as sut]
            [clojure.test :refer [deftest is]]))

; https://adventofcode.com/2026/day/2

(deftest test-part-1
  (is (zero? (sut/part-1 "")))
  (is (= 1 (sut/part-1 "o")))
  (is (= 4 (sut/part-1 "b")))
  (is (= 4 (sut/part-1 "ob")))
  (is (= 10 (sut/part-1 "bb")))
  (is (= 16 (sut/part-1 "obbvb")))
  (is (= 11 (sut/part-1 "roygbv")))
  (is (= 30 (sut/part-1 "vbgyor")))
  (is (= 35 (sut/part-1 "vvvvvv")))
  (is (= 3756 (sut/part-1 input/data))))

(deftest test-part-2
  (is (= 32 (sut/part-2 "rybryb")))
  (is (= 33 (sut/part-2 "vrvbvg")))
  (is (= 55 (sut/part-2 "groovyyoyo")))
  (is (= 103 (sut/part-2 "roygbvroygbvroygbv")))
  (is (= 6247 (sut/part-2 input/data))))
