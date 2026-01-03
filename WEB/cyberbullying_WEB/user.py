from flask import *
from database import *

user=Blueprint("user",__name__)

@user.route("/user")
def user_home():
    return render_template("user.html")
