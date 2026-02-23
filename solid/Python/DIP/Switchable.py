class Switchable:
    def turn_on(self):
        pass


class Light(Switchable):
    def turn_on(self):
        pass


class Switch:
    def __init__(self, device: Switchable):
        self.device = device
