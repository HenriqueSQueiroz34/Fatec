def main():
    ma:int = [[0]*8]*8
    n:int = 1

    for l in range(len(ma)):
        for c in range(len(ma)):
            ma[l][c] = n
            n *= 2
            print(ma[l][c], end=' ')
        print()
    
if __name__ == "__main__":
    main()