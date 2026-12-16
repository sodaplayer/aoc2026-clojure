(ns aoc2026.day3
  (:require
   [aoc2026.util :as util]
   [clojure.string :as str]))

(def test-grid "#..#\n.##.\n.##.\n#..#")

(defn parse [rows]
  (keep-indexed (fn [x ch]
                  ))
  rows)

(parse (str/split-lines test-grid))

(defn row-pairs [xs]
  (for [x1 xs
        x2 xs
        :when (< x1 x2)]
    [x1 x2]))

(defn len [[x1 x2]] (- x2 x1))

(defn has-opposite? [row [[x1 x2]]]
  (and (contains? row x1)
       (contains? row x2)))
