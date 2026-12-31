(define/contract (intersection nums1 nums2)
  (-> (listof exact-integer?) (listof exact-integer?) (listof exact-integer?))
  (foldl
    (lambda (a acc)
      (if (and (member a nums2) (not (member a acc)))
        (cons a acc)
        acc))
    '()
    nums1))
