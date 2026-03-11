def compute_stats(file):
    total = 0
    sum_val = 0
    min_val = None
    max_val = None

    try:
        with open(file, "r") as f:
            for line in f:
                num = int(line.strip())

                total += 1
                sum_val += num

                if min_val is None or num < min_val:
                    min_val = num

                if max_val is None or num > max_val:
                    max_val = num

        average = round(sum_val / total)

        print("total =", total)
        print("summation =", sum_val)
        print("average =", average)
        print("Minimum =", min_val)
        print("Maximum =", max_val)

    except Exception as e:
        print("Error:", e)


compute_stats("random_nums.txt")
