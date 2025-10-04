import tkinter as tk
from tkinter import ttk
import math
import pickle

class MaclaurinCalculator(tk.Tk):
    def __init__(Maclaurin):
        super().__init__()
        Maclaurin.title("Maclaurin Calculator")
        Maclaurin.configure(bg="#c93790")  # Background color

        Maclaurin.label_x = ttk.Label(Maclaurin, text="Enter x:", background="#8e4e0b", font=('Arial', 10, 'bold'))
        Maclaurin.entry_x = ttk.Entry(Maclaurin, width=50)
        Maclaurin.label_terms = ttk.Label(Maclaurin, text="Enter number of terms:", background="#8e4e0b", font=('Arial', 10, 'bold'))
        Maclaurin.entry_terms = ttk.Entry(Maclaurin, width=50)
        Maclaurin.calculate_button = ttk.Button(Maclaurin, text="Calculate", command=Maclaurin.calculate, style='TButton')

        Maclaurin.result_label = ttk.Label(Maclaurin, text="Result:", font=('Arial', 12, 'bold'), wraplength=900, justify=tk.LEFT, background="#8e4e0b")

        Maclaurin.label_x.grid(row=0, column=0, sticky=tk.W, padx=10, pady=10)
        Maclaurin.entry_x.grid(row=0, column=1, padx=10, pady=10)
        Maclaurin.label_terms.grid(row=1, column=0, sticky=tk.W, padx=10, pady=10)
        Maclaurin.entry_terms.grid(row=1, column=1, padx=10, pady=10)
        Maclaurin.calculate_button.grid(row=2, column=0, columnspan=2, pady=15)
        Maclaurin.result_label.grid(row=3, column=0, columnspan=2, pady=15, padx=10)

        Maclaurin.update_idletasks()
        width = Maclaurin.winfo_width()
        height = Maclaurin.winfo_height()
        x_offset = (Maclaurin.winfo_screenwidth() - width) // 2
        y_offset = (Maclaurin.winfo_screenheight() - height) // 2
        Maclaurin.geometry(f'+{x_offset}+{y_offset}')

        style = ttk.Style()
        style.configure('TButton', background='#8e4e0b', font=('Arial', 10, 'bold'))

    def calculate(Maclaurin):
        try:
            x_value = float(Maclaurin.entry_x.get())
            terms   = int(Maclaurin.entry_terms.get())

            result_e              =Maclaurin.maclaurin_e(x_value, terms)
            result_sin            =Maclaurin.maclaurin_sin(x_value, terms)
            result_cos            =Maclaurin.maclaurin_cos(x_value, terms)
            result_ln_one_plus_x  =Maclaurin.maclaurin_ln_one_plus_x(x_value, terms)

            result_text = (
                f"e^  {x_value}    = {result_e}\n           "
                f"sin({x_value})   =  {result_sin}\n        "
                f"cos({x_value})   =  {result_cos}\n        "
                f"ln(1+{x_value})  =  {result_ln_one_plus_x}"
            )
            Maclaurin.result_label.config(text=result_text)
        except ValueError:
            Maclaurin.result_label.config(text="Please enter valid numeric values.")

    def maclaurin_e(Maclaurin, x, n):
        result = 0
        for i in range(n):
            result += (x **
                       i) / math.factorial(i)
        return result

    def maclaurin_sin(Maclaurin, x, n):
        result = 0
        for i in range(n):
            result += ((-1) ** i) * (x ** (2 * i + 1)) / math.factorial(2 * i + 1)
        return result

    def maclaurin_cos(Maclaurin, x, n):
        result = 0
        for i in range(n):
            result += ((-1) ** i) * (x ** (2 * i)) / math.factorial(2 * i)
        return result

    def maclaurin_ln_one_plus_x(Maclaurin, x, n):
        result = 0
        term = x
        for i in range(1, n + 1):
            result += term
            term *= -x * i / (i + 1)
        return result


if __name__ == "__main__":
    app = MaclaurinCalculator()
    app.configure(bg="black")
    app.mainloop()