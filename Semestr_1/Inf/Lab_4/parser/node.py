from dataclasses import dataclass, field
class Node():
    pass
    def to_string(self, d):
        return ""


@dataclass
class String(Node):
    value: str

    def to_string(self, d):
        return " "*d + f"[String]: {self.value}"

@dataclass
class Number(Node):
    value: str

    def to_string(self, d):
        return " "*d +f"[Number]: {self.value}"


@dataclass
class Boolean(Node):
    value: str

    def to_string(self, d):
        return " "*d + f"[Boolean]: {self.value}"


@dataclass
class Attribute(Node):
    key: str
    value: Node

    def to_string(self, d):
        if (isinstance(self.value, String) or isinstance(self.value, Number) or isinstance(self.value, Boolean) or isinstance(self.value, Null) ):
            return " "*d + self.key + " " + self.value.to_string(0)
        else:
            return " "*d + self.key + " " + self.value.to_string(d+2)
        


@dataclass
class Array(Node):
    elements: list[Node] = field(default_factory=list)
    def add_el(self, el: Node):
        self.elements.append(el)

    def to_string(self, d):
        s = "[Array]:\n"
        for el in self.elements:
            s += el.to_string(d+2) + "\n"
        return s


@dataclass
class Object(Node):
    objects: list[Node] = field(default_factory=list)
    def add_object(self, obj: Node):
        self.objects.append(obj)
    def to_string(self, d):
        s = "[Object]:\n"
        for el in self.objects:
            s += el.to_string(d+2) + "\n"
        return s

@dataclass
class Null(Node):
    pass
    def to_string(self, d):
        return " "*d + "Null"
