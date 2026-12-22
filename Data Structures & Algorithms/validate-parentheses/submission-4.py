class Solution:
    def isValid(self, s: str) -> bool:
        table = {"{": "}", "[": "]", "(": ")"}
        ls = ["{", "[", "("]
        stack = []
        for let in s:
            if let in ls:
                stack.append(let)
            else:
                if (len(stack) == 0):
                    return False
                popped = stack.pop()
                if table[popped] == let:
                    continue
                else:
                    return False
        
        if (len(stack) == 0):
            return True
        return False