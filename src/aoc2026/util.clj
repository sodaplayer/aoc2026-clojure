(ns aoc2026.util
  (:require [clojure.java.io :as io]))

(defn read-input [filename]
  (slurp (io/resource (str "inputs/" filename))))
