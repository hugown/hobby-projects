import FreeSimpleGUI as sg
import random
from playsound3 import playsound

import os
directory = os.path.dirname(__file__)
finished_sound = os.path.join(directory, './finished.mp3')

# Generate a random time between two input minutes
def gen_time(input1, input2):
    min = 5
    max = 15

    input_min = input1.replace(",", ".")
    input_max = input2.replace(",", ".")

    try:
        if (input_min != ""):
            min = float(input_min)
        if (input_max != ""):
            max = float(input_max)
    except:
        return -1

    if min < 0 or max < 0:
        return -2

    if min > max:
        temp = min
        min = max
        max = temp

    result = random.random() * (max - min) + min

    if result == 0:
        return 1.0 / 60
    else:
        return result
    


# Get minutes as a formatted string
def time_string(time):
    minutes = int(time)
    seconds = int((time - minutes) * 60)

    min = "minuter"
    sec = "sekunder"

    if minutes == 1:
        min = "minut"
    
    if seconds == 1:
        sec = "sekund"

    return f"{minutes} {min}, {seconds} {sec}"

    

# Code related to the windows
sg.theme('Dark Red 1')

layout1 = [ [sg.Text('Hugos enkla julklappsspelstidtagningsapplikation!', font=("", 12, "bold"))],
            [sg.Text('Slå på ljudet för bästa upplevelse', font=("", 8, "italic"), justification="center", expand_x=True)],
            [sg.Text('Minsta tillåtna antal minuter:', expand_x = True), sg.InputText(size=(25))],
            [sg.Text('Max antal tillåtna minuter:', expand_x = True), sg.InputText(size=(25))],
            [sg.Button('Starta', expand_x=True)] ]

layout2 = [ [sg.Text('Spelet är igång! Sluta läsa, börja spela!')],
            [sg.Text('Kör hårt!', font=("", 14, "bold"), expand_x=True, justification="center")],
            [sg.Button('Stopp', expand_x=True)] ]

layout3 = [ [sg.Text('TIDEN ÄR UTE, SLUTA SPELA!', font=("", 20, "bold"), expand_x=True, justification="center")],
            [sg.Text('Tack för att ni använt Hugos enkla julklappsspelstidtagningsapplikation', justification="center", expand_x=True)],
            [sg.Text(key='-TIME-', p=(5,(0,10)), justification="center", expand_x=True, font=("", 12, "bold"))],
            [sg.Button('Visa Tiden', expand_x=True), sg.Button('Avsluta', expand_x=True)] ]



# The actual program
window1 = sg.Window('Julklappsspelet!', layout1)

while True:
    event, values = window1.read()
    if event == sg.WIN_CLOSED:
        break
    
    if event == 'Starta':
        time = gen_time(values[0], values[1])

        if time == -1:
            sg.popup("Du måste skriva in faktiska tal...")
        elif time == -2:
            sg.popup("Det funkar inte med negativ tid!")

        else:
            window1.close()
            window2 = sg.Window('Julklappsspelet!', layout2)
            window2.timer_start(time * 60 * 1000, repeating=False)
            
            while True:
                event, values = window2.read()
                if event == sg.WIN_CLOSED or event == 'Stopp':
                    break
                
                if event == sg.EVENT_TIMER:
                    window2.close()
                    window3 = sg.Window('Julklappsspelet!', layout3)
                    try:
                        playsound(finished_sound)
                    except:
                        print("Sound not found")
                    
                    while True:
                        event, values = window3.read()
                        if event == sg.WIN_CLOSED or event == 'Avsluta':
                            break
                        else:
                            window3['-TIME-'].update("Spelet pågick i: " + time_string(time))
                    
                    window3.close()
                    break
            
            window2.close()
            break  

window1.close() 