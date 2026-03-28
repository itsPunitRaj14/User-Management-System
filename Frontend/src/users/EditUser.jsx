import axios from "axios";
import React, { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";

export default function EditUser() {
  const navigate = useNavigate();
  const { id } = useParams();

  const [user, setUser] = useState({
    name: "",
    username: "",
    email: "",
  });


  const handleChange = (e) => {
    setUser({ ...user, [e.target.name]: e.target.value });
  };


  const fetchUser = async () => {
    try {
      const response = await axios.get(`http://localhost:8086/userapi/${id}`);
      setUser(response.data);
    } catch (error) {
      console.error("Error fetching user:", error);
    }
  };

  useEffect(() => {
    fetchUser();
  }, [id]);


  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await axios.put(`http://localhost:8086/userapi/${id}`, user);

      alert("User updated successfully!");
      navigate("/");
    } catch (error) {
      if (error.response && error.response.data) {
        const data = error.response.data;

        if (data.errorMessage) {
          alert(data.errorMessage);
        } 
        else {
          alert(Object.values(data).join(", "));
        }
      } else {
        alert("Something went wrong");
      }
    }
  };

  return (
    <div className="container">
      <div className="row">
        <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
          <h2 className="text-center m-4">Edit User</h2>

          <form onSubmit={handleSubmit}>
            <div className="mb-3">
              <label className="form-label">Name</label>
              <input
                type="text"
                className="form-control"
                placeholder="Enter your name"
                name="name"
                value={user.name}
                onChange={handleChange}
              />
            </div>

            <div className="mb-3">
              <label className="form-label">Username</label>
              <input
                type="text"
                className="form-control"
                placeholder="Enter your username"
                name="username"
                value={user.username}
                onChange={handleChange}
              />
            </div>

            <div className="mb-3">
              <label className="form-label">E-mail</label>
              <input
                type="text"
                className="form-control"
                placeholder="Enter your email"
                name="email"
                value={user.email}
                onChange={handleChange}
              />
            </div>

            <button type="submit" className="btn btn-outline-primary">
              Update
            </button>

            <Link className="btn btn-outline-danger mx-2" to="/">
              Cancel
            </Link>
          </form>
        </div>
      </div>
    </div>
  );
}