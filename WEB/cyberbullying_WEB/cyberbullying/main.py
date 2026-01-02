from flask import *
from database import *
from public import public
from admin import admin
from user import user
from cybercell import cybercell
from api import api


app=Flask(__name__)

app.secret_key="fgghjkdfg"
app.register_blueprint(public)
app.register_blueprint(admin)
app.register_blueprint(user)
app.register_blueprint(cybercell)
app.register_blueprint(api)




app.run(debug=True,host="0.0.0.0",port=5003)