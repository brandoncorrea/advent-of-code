(ns aoc.y2026.day03-spec
  (:require [aoc.y2026.day03 :as sut]
            [aoc.input.y2026.day03 :as input]
            [speclj.core #?(:cljs :refer-macros :default :refer) [context describe it should=]]))

; https://adventofcode.com/2026/day/3

(describe "Year 2026 Day 3"

  (context "Part 1"
    (it "Solves Part 1"
      (should= 0 (sut/part-1 "..\n.."))
      (should= 1 (sut/part-1 "##\n##"))
      (should= 1 (sut/part-1 "#.#\n...\n#.#")))

    (context "Sample Data"
      (it "one square"
        (doseq [forest ["#...#\n.....\n.....\n.....\n#...#"
                        ".#..#\n.....\n.....\n.#..#\n....."
                        ".....\n.....\n.##..\n.##..\n....."
                        "#.###\n.##.#\n##.##\n.#.#.\n.##.#"]]
          (should= 1 (sut/part-1 forest))))

      (it "two squares"
        (doseq [forest ["#..#\n.##.\n.##.\n#..#"
                        "#...#\n.....\n..#.#\n.....\n#.#.#"
                        "#...#..\n.......\n..#...#\n.......\n#...#..\n.......\n..#...#"
                        ".##..\n.##.#\n.....\n#.##.\n..##."]]
          (should= 2 (sut/part-1 forest))))

      (it "other samples"
        (should= 5 (sut/part-1 "#.#.#\n.....\n#.#.#\n.....\n#.#.#"))
        (should= 30 (sut/part-1 "#####\n#####\n#####\n#####\n#####")))
      )

    (it "Input Data"
      (should= 347 (sut/part-1 input/data)))
    )

  #_(context "Part 2"
    (it "Solves Part 2"
      (should= 1 (sut/part-2 1)))

    #_(it "Sample Data"
      (should= 1 (sut/part-2 sample/data)))

    #_(it "Input Data"
      (should= 1 (sut/part-2 input/data)))
    )
  )
