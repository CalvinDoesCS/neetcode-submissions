class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:


        # Dictionary map the row #, col #, box # to their corresponding set.
        rows = defaultdict(set) 
        columns = defaultdict(set)
        boxes = defaultdict(set)

        for i in range(9):
            for j in range(9):
                num = board[i][j]
                if board[i][j] == ".":
                    continue

                box_num = i // 3 + 3 * (j // 3)

                if (num in rows[i] 
                    or num in columns[j]
                    or num in boxes[box_num]):
                    return False

                rows[i].add(num)
                columns[j].add(num)
                boxes[box_num].add(num)
        return True


