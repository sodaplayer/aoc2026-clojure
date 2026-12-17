(ns aoc2026.day3
  (:require
   [aoc2026.util :as util]
   [clojure.string :as str]))

(defn parse-row [row]
  (into #{}
    (keep-indexed
      (fn [x ch]
        (when (= ch \#) x))
      row)))

(defn parse-grid [text]
  (->> text
       str/split-lines
       (mapv str/trim)
       (mapv parse-row)))

(def test-grid1
  (parse-grid "#.#.#
              .....
              #.#.#
              .....
              #.#.#"))

(def day3-input (parse-grid (util/read-input "day3")))

(defn row-pairs [xs]
  (for [x1 xs
        x2 xs
        :when (< x1 x2)]
    [x1 x2]))

(defn opposite-corners? [row [x1 x2]]
  (and (some? row)
    (contains? row x1)
    (contains? row x2)))

(defn count-squares [grid]
  (count
    (for [[idx row] (map-indexed vector grid)
          [x1 x2] (row-pairs row)
          :let [side-length (- x2 x1)
                bottom-row (nth grid (+ idx side-length) nil)]
          :when (opposite-corners? bottom-row [x1 x2])]
      true)))

(count-squares day3-input)
