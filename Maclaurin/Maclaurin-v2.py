import tkinter as tk
from tkinter import ttk
import math

class MaclaurinCalculator(tk.Tk):
    def __init__(Maclaurin):
        super().__init__()
        Maclaurin.title("Maclaurin Calculator")
        Maclaurin.configure(bg="#c93790")  

        Maclaurin.label_x = ttk.Label(Maclaurin, text="Enter x:", background="#8e4e0b", font=('Arial', 10, 'bold'))
        Maclaurin.entry_x = ttk.Entry(Maclaurin, width=50)
        Maclaurin.label_terms = ttk.Label(Maclaurin, text="Enter number of terms:", background="#8e4e0b", font=('Arial', 10, 'bold'))
        Maclaurin.entry_terms = ttk.Entry(Maclaurin, width=50)

        Maclaurin.label_fanction= ttk.Label(Maclaurin, text="Selected Function :", background="#8e4e0b", font=('Arial', 10, 'bold'))
        Maclaurin.function_var = tk.StringVar()
        Maclaurin.selected_function = ttk.Combobox(Maclaurin, textvariable=Maclaurin.function_var, values=('e^x', 'sin(x)', 'cos(x)', 'ln(1+x)'))
        Maclaurin.selected_function.set('e^x')

        Maclaurin.calculate_button = ttk.Button(Maclaurin, text="Calculate", command=Maclaurin.calculate, style='TButton')

        Maclaurin.result_label = ttk.Label(Maclaurin, text="Result:", font=('Arial', 12, 'bold'), wraplength=900, justify=tk.LEFT, background="#8e4e0b")

        Maclaurin.label_x.grid(row=0, column=0, sticky=tk.W, padx=10, pady=10)
        Maclaurin.entry_x.grid(row=0, column=1, padx=10, pady=10)

        Maclaurin.label_terms.grid(row=1, column=0, sticky=tk.W, padx=10, pady=10)
        Maclaurin.entry_terms.grid(row=1, column=1, padx=10, pady=10)

        Maclaurin.label_fanction.grid(row=2, column=0, sticky=tk.W, padx=10, pady=10)
        Maclaurin.selected_function.grid(row=2, column=1, sticky=tk.E, padx=10, pady=10)

        Maclaurin.calculate_button.grid(row=3, column=0, columnspan=2, pady=15)
        Maclaurin.result_label.grid(row=4, column=0, columnspan=2, pady=15, padx=10)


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
            selected_function = Maclaurin.function_var.get()

            if not 0 < x_value <= 1:
                Maclaurin.result_label.config(text="Please enter an x value greater than 0 and less than or equal to 1")

            elif terms > 85:
                Maclaurin.result_label.config(text="Please enter an terms value less than or equal to 85")
            else:
                if selected_function == 'e^x':
                    result = Maclaurin.maclaurin_e(x_value, terms)
                    result_text = f"e^  {x_value}    =  {result}         "
                elif selected_function == 'sin(x)':
                    result = Maclaurin.maclaurin_sin(x_value, terms)
                    result_text = f"sin({x_value})   =  {result}        "
                elif selected_function == 'cos(x)':
                    result = Maclaurin.maclaurin_cos(x_value, terms)
                    result_text = f"cos({x_value})   =  {result}       "
                elif selected_function == 'ln(1+x)':
                    result = Maclaurin.maclaurin_ln_one_plus_x(x_value, terms)
                    result_text = f"ln(1+{x_value})  =  {result}"
                else:
                    Maclaurin.result_label.config(text="Invalid function selection")
                    return

                Maclaurin.result_label.config(text=result_text)
        except ValueError:
            Maclaurin.result_label.config(text="Please enter valid numeric values.")

    def maclaurin_e(Maclaurin, x, n):
        result = 0
        for i in range(n):
            result += (x ** i) / math.factorial(i)
        return float(result)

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
        for i in range(n):
            result += ((-1) ** i) * (x ** (i + 1)) / (i + 1)
        return result

if __name__ == "__main__":
    app = MaclaurinCalculator()
    app.configure(bg="black")
    app.mainloop()