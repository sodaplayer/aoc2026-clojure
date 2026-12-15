(ns aoc2026.day2
  (:require
   [aoc2026.util :as util]
   [clojure.string :as str]))

(def test-string1 "obbvb")
(def test-string2 "vbgyor")
(def test-string3 "vvvvvv")

;; (def distances
;;   ; 0 1 2 3 4 5
;;   ; r o y g b v
;;   [[6 1 2 3 4 5]   ; r 0
;;    [5 6 1 2 3 4]   ; o 1
;;    [4 5 6 1 2 3]   ; y 2
;;    [3 4 5 6 1 2]   ; g 3
;;    [2 3 4 5 6 1]   ; b 4
;;    [1 2 3 4 5 6]]) ; v 5

(def idx
  {\r 0
   \o 1
   \y 2
   \g 3
   \b 4
   \v 5})

;; (defn lookup [current next]
;;  (get-in distances [(idx current) (idx next)]))

;; (seq test-string)
;; (lookup \r \v))

(defn follow [[state distance] waypoint]
  [waypoint
   (+ distance
     (lookup state waypoint))])

(defn run [inst-str]
  (second (reduce follow [\r 0] (seq inst-str))))

;; (run test-string1)
;; (run test-string2)
;; (run test-string3)

(defn lookup [current next]
  (inc (mod (dec (- (idx next) (idx current))) 6)))

(lookup \r \r)
(lookup \o \r)

(def day2-input (str/trim (util/read-input "day2")))

;; Part 1
(run day2-input)

;; Part 2
(frequencies day2-input)
;; {\b 229, \g 182, \o 296, \r 182, \v 117}

(+ (* 6 182) ; r
   5 ; r -> v
   (* 6 (dec 117)) ; v
   5 ; v -> b
   (* 6 (dec 229)) ; b
   5 ; b -> g
   (* 6 (dec 182)) ; g
   4 ; g -> o (no y)
   (* 6 (dec 296))) ; o
