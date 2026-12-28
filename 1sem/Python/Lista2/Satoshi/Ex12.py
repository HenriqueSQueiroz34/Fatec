from random import randint as rand

def main():
    tabuleiro:int = [[0]*8]*8
    pecas:int = [0]*7

    for l in range(len(tabuleiro)):
        for c in range(len(tabuleiro)):
            tabuleiro[l][c] = rand(1,7)
            print(tabuleiro[l][c])
            pecas[tabuleiro[l][c]-1]+=1
    print(pecas)

if __name__ == '__main__':
    main()