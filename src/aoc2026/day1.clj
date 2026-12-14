(ns aoc2026.day1
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def test-numbers [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76])

;; (def freqs (frequencies test-numbers))
;; (def sorted-freqs (sort-by val > freqs))
;; (reduce * (map key (take 3 sorted-freqs)))

(->> test-numbers
     frequencies
     (sort-by val >)
     (take 3)
     (map key)
     (reduce *))

(defn read-input [filename]
  (slurp (io/resource (str "inputs/" filename))))

(defn parse-lines
  ([text]   (str/split-lines text))
  ([f text] (map f (str/split-lines text))))

(def day1-input
  (parse-lines parse-long (read-input "day1")))

;; Part 1
(->> day1-input
     frequencies
     (sort-by val >)
     (take 3)
     (map key)
     (reduce *))

;; Part 2
(->> day1-input
     frequencies
     (sort-by val <)
     (take 3)
     (map key)
     (reduce *))
