(ns aoc.y2026.day02-spec
  (:require [aoc.y2026.day02 :as sut]
            [aoc.input.y2026.day02 :as input]
            [speclj.core #?(:cljs :refer-macros :default :refer) [context describe it should=]]))

; https://adventofcode.com/2026/day/2

(describe "Year 2026 Day 2"

  (context "Part 1"
    (it "Solves Part 1"
      (should= 0 (sut/part-1 ""))
      (should= 1 (sut/part-1 "o"))
      (should= 4 (sut/part-1 "b"))
      (should= 4 (sut/part-1 "ob"))
      (should= 10 (sut/part-1 "bb")))

    (it "Sample Data"
      (should= 16 (sut/part-1 "obbvb"))
      (should= 11 (sut/part-1 "roygbv"))
      (should= 30 (sut/part-1 "vbgyor"))
      (should= 35 (sut/part-1 "vvvvvv")))

    (it "Input Data"
      (should= 3756 (sut/part-1 input/data)))
    )

  (context "Part 2"
    (it "Sample Data"
      (should= 32 (sut/part-2 "rybryb"))
      (should= 33 (sut/part-2 "vrvbvg"))
      (should= 55 (sut/part-2 "groovyyoyo"))
      (should= 103 (sut/part-2 "roygbvroygbvroygbv")))

    (it "Input Data"
      (should= 6247 (sut/part-2 input/data)))
    )
  )
