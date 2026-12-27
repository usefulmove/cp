(define/contract (majority-element nums)
  (-> (listof exact-integer?) exact-integer?)
    (list-ref (sort nums <) (arithmetic-shift (length nums) -1)))
