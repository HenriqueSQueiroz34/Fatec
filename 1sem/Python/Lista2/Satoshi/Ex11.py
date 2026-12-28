def main():
    ma:int = [[0]*8]*8

    for z in range(1,5):
        for l in range(z-1,len(ma)-z+1):
            for c in range(z-1,len(ma)-z+1):
                ma[l][c] = z
    print(ma)

if __name__ == '__main__':
    main()