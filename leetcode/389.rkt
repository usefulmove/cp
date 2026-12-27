(define/contract (find-the-difference s t)
  (-> string? string? char?)
  (integer->char
    (apply bitwise-xor
      (map char->integer (string->list (string-append s t))))))
