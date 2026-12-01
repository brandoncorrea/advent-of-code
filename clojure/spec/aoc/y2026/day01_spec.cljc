(ns aoc.y2026.day01-spec
  (:require [aoc.y2026.day01 :as sut]
            [aoc.input.y2026.day01 :as input]
            [aoc.sample.y2026.day01 :as sample]
            [speclj.core #?(:cljs :refer-macros :default :refer) [context describe it should=]]))

; https://adventofcode.com/2026/day/1

(describe "Year 2026 Day 1"

  (context "Part 1"
    (it "Solves Part 1"
      (should= 0 (sut/part-1 ""))
      (should= 1 (sut/part-1 "1"))
      (should= 2 (sut/part-1 "1 2"))
      (should= 30 (sut/part-1 "2 3 5 7"))
      (should= 42 (sut/part-1 "2 2 3 3 5 7 7")))

    (it "Sample Data"
      (should= 186276 (sut/part-1 sample/data)))

    (it "Input Data"
      (should= 43117448 (sut/part-1 input/data)))
    )

  (context "Part 2"
    (it "Solves Part 2"
      (should= 0 (sut/part-2 ""))
      (should= 1 (sut/part-2 "1"))
      (should= 2 (sut/part-2 "1 2"))
      (should= 30 (sut/part-2 "2 3 5 7"))
      (should= 110 (sut/part-2 "2 3 3 5 7 7 11")))

    (it "Sample Data"
      (should= 193050 (sut/part-2 sample/data)))

    (it "Input Data"
      (should= 9623400 (sut/part-2 input/data)))
    )
  )
