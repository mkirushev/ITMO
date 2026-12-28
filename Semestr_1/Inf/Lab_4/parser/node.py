from dataclasses import dataclass, field
class Node():
    pass


@dataclass
class String(Node):
    value: str

@dataclass
class Number(Node):
    value: str


@dataclass
class Boolean(Node):
    value: str


@dataclass
class Attribute(Node):
    key: str
    value: Node


@dataclass
class Array(Node):
    elements: list[Node] = field(default_factory=list)
    def add_el(self, el: Node):
        self.elements.append(el)


@dataclass
class Object(Node):
    objects: list[Node] = field(default_factory=list)
    def add_object(self, obj: Node):
        self.objects.append(obj)

@dataclass
class Null(Node):
    pass