class Solution:
    def evalRPN(self, tokens: List[str]) -> int:
        stack = []

        for token in tokens:
            if token.lstrip("-").isdigit():
                stack.append(token)
            else:
                num2 = int(stack.pop())
                num1 = int(stack.pop())
                num = 0
                if token == "+":
                    num = num1 + num2
                elif token == "-":
                    num = num1 - num2
                elif token == "*":
                    num = num1 * num2
                else:
                    num = num1 / num2
                stack.append(num)
        
        return int(stack.pop())
