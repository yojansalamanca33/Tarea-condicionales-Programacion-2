N=input("introdusca la edad: ")
A=input("introdusca el apellido: ")
E=int(input("introdusca la edad: "))
S=input("Sexo:(f) (M) ").lower()
if E<18 and E>=0:
    print("menor de edad")
elif E>=18 and E>=100:
    print("Mayor de edad")
else :
    print("introdusca un numero valido >:v" )
if S=="f":
    print("sexo femenino")
elif S=="m":
    print("Sexo masculino")
else:
    print("introdusca informacion validad (F) o (M)")
