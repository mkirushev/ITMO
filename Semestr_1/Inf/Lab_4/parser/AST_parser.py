from lexer.tokenizer import tokenize, printTokens
from node import *
from lexer.tokens import *
    
tokens = tokenize('''active: true
server:
  protocols:
    - http
    - grpc
  ports:
    - http: 8080
    - grpc: 50051
  admin_id: null
  retry_after: 1.5
  db:
    username: "admin"
    password: "admin"\n''')


class Parser:
    def __init__(self, tokens):
        self.tokens = tokens
        self.pos = 0
        self.indx = 0

    def next_token(self):
        self.pos += 1

    def current_token(self):
        if self.pos < len(self.tokens):
            return self.tokens[self.pos]
        return None


    def skip_space(self):
        cnt = 0
        if self.peek_token().get_type() != TokenType.SPACE and self.current_token().get_type() == TokenType.SPACE:
            self.next_token()
        else:
            while self.pos < len(self.tokens) and self.current_token().get_type()== TokenType.SPACE:
                cnt += 1
                self.next_token()
        return cnt

        
    def peek_token(self):
        if self.pos + 1 >= len(self.tokens):
            return None
        return self.tokens[self.pos+1]

    
    def parse_scalar(self):
        token = self.current_token()
        self.next_token()

        if token.get_type() == TokenType.NUMBER:
            return Number(token.get_value())
        elif token.get_type() == TokenType.STRING or token.get_type() == TokenType.IDENTIFIER:
            return String(token.get_value())
        elif token.get_type() == TokenType.BOOL:
            return Boolean(token.get_value())
        elif token.get_type() == TokenType.NULL:
            return Null()


    def parse_value(self):
        #self.skip_space()
        token = self.current_token()

        if self.peek_token() != None and self.peek_token().get_type() == TokenType.ASSIGN:
            return self.parse_attribute(token)
        elif token.get_type() in (TokenType.STRING, TokenType.NUMBER, TokenType.IDENTIFIER, TokenType.BOOL, TokenType.NULL):
            return self.parse_scalar()
        elif token.get_type() == TokenType.SPACE:
            self.skip_space()
            return self.parse_value()


    def parse_attribute(self, key):
        self.next_token()
        self.next_token()
        self.next_token()
        ind_new = self.skip_space()
        if self.current_token().get_type() == TokenType.DASH:
            value = self.parse_array()
            return Attribute(key.get_value(), value)
        if ind_new == 0:
            value = self.parse_value()
            return Attribute(key.get_value(), value)
        elif ind_new > self.indx:
            self.indx = ind_new
            value = self.parse_object(ind_new)
            return Attribute(key.get_value(), value)
        elif ind_new < self.indx:
            return self.parse_object(ind_new)


    def parse_array(self):
        arr = Array()
        while True:
            self.next_token()
            self.skip_space()
            if self.current_token().get_type() == TokenType.DASH:
                self.next_token()
                self.skip_space()
            arr.add_el(self.parse_value())
            if self.peek_token() == None or self.peek_token().get_type() != TokenType.SPACE:
                break
        return arr



    def parse_object(self, ind):
        obj = Object()
        while self.pos < len(self.tokens):
            if self.tokens[self.pos].get_type() == TokenType.LF:
                if self.pos + 1 == len(self.tokens) or ind < self.indx:
                    self.indx = ind
                    return obj
                else:
                    self.pos += 1
            obj.add_object(self.parse_value())



parser = Parser(tokens)

obj = parser.parse_object(0)
print(obj.to_string(0))
