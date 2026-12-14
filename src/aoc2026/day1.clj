(ns aoc2026.day1)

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
